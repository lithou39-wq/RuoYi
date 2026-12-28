import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeTeamVO, EmeTeamForm, EmeTeamQuery } from '@/api/eme/emeTeam/types';

/**
 * 查询应急救援队伍列表
 * @param query
 * @returns {*}
 */

export const listEmeTeam = (query?: EmeTeamQuery): AxiosPromise<EmeTeamVO[]> => {
  return request({
    url: '/eme/emeTeam/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询所有应急救援队伍列表
 * @param query
 * @returns {*}
 */

export const listAllEmeTeam = (query?: EmeTeamQuery): AxiosPromise<EmeTeamVO[]> => {
  return request({
    url: '/eme/emeTeam/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急救援队伍详细
 * @param id
 */
export const getEmeTeam = (id: string | number): AxiosPromise<EmeTeamVO> => {
  return request({
    url: '/eme/emeTeam/' + id,
    method: 'get'
  });
};

/**
 * 新增应急救援队伍
 * @param data
 */
export const addEmeTeam = (data: EmeTeamForm) => {
  return request({
    url: '/eme/emeTeam',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急救援队伍
 * @param data
 */
export const updateEmeTeam = (data: EmeTeamForm) => {
  return request({
    url: '/eme/emeTeam',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急救援队伍
 * @param id
 */
export const delEmeTeam = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeTeam/' + id,
    method: 'delete'
  });
};
