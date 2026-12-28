import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { ZoneInfoVO, ZoneInfoForm, ZoneInfoQuery } from '@/api/pls/zoneInfo/types';

/**
 * 查询区域边界信息列表
 * @param query
 * @returns {*}
 */

export const listZoneInfo = (query?: ZoneInfoQuery): AxiosPromise<ZoneInfoVO[]> => {
  return request({
    url: '/pls/zoneInfo/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询区域边界信息全量列表
 * @returns {*}
 */
export const listAllZoneInfo = (): AxiosPromise<ZoneInfoVO[]> => {
  return request({
    url: '/pls/zoneInfo/listAll',
    method: 'get'
  });
};

/**
 * 查询区域边界信息详细
 * @param id
 */
export const getZoneInfo = (id: string | number): AxiosPromise<ZoneInfoVO> => {
  return request({
    url: '/pls/zoneInfo/' + id,
    method: 'get'
  });
};

/**
 * 新增区域边界信息
 * @param data
 */
export const addZoneInfo = (data: ZoneInfoForm) => {
  return request({
    url: '/pls/zoneInfo',
    method: 'post',
    data: data
  });
};

/**
 * 修改区域边界信息
 * @param data
 */
export const updateZoneInfo = (data: ZoneInfoForm) => {
  return request({
    url: '/pls/zoneInfo',
    method: 'put',
    data: data
  });
};

/**
 * 删除区域边界信息
 * @param id
 */
export const delZoneInfo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/pls/zoneInfo/' + id,
    method: 'delete'
  });
};
