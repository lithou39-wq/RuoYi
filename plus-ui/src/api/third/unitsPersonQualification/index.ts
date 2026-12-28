import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsPersonQualificationVO, UnitsPersonQualificationForm, UnitsPersonQualificationQuery } from '@/api/third/unitsPersonQualification/types';

/**
 * 查询第三方人员资质列表
 * @param query
 * @returns {*}
 */

export const listUnitsPersonQualification = (query?: UnitsPersonQualificationQuery): AxiosPromise<UnitsPersonQualificationVO[]> => {
  return request({
    url: '/third/unitsPersonQualification/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方人员资质列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsPersonQualification = (query?: UnitsPersonQualificationQuery): AxiosPromise<UnitsPersonQualificationVO[]> => {
  return request({
    url: '/third/unitsPersonQualification/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方人员资质详细
 * @param id
 */
export const getUnitsPersonQualification = (id: string | number): AxiosPromise<UnitsPersonQualificationVO> => {
  return request({
    url: '/third/unitsPersonQualification/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方人员资质
 * @param data
 */
export const addUnitsPersonQualification = (data: UnitsPersonQualificationForm) => {
  return request({
    url: '/third/unitsPersonQualification',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方人员资质
 * @param data
 */
export const updateUnitsPersonQualification = (data: UnitsPersonQualificationForm) => {
  return request({
    url: '/third/unitsPersonQualification',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方人员资质
 * @param id
 */
export const delUnitsPersonQualification = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsPersonQualification/' + id,
    method: 'delete'
  });
};
